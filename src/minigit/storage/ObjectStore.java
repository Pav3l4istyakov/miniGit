package minigit.storage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class ObjectStore {
    private final Path root;

    public ObjectStore(Path root){
        this.root = root;
    }
    public String save(byte[] data){

    }

    public byte[] load(String hash){

    }

    public boolean exists(String hash){
        try {
            return Files.exists(getObjectPath(hash));

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private Path getObjectPath(String hash){
        if(hash==null|| !hash.matches("[0-9a-f]{64}")){
            throw new IllegalArgumentException("Invalid SHA-256 hash");
        }
        return root.resolve(hash.substring(0,2)).resolve(hash.substring(2));


    }

}
