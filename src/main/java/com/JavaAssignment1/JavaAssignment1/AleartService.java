package com.JavaAssignment1.JavaAssignment1;

public class AleartService
{
    private Notifier notifier;
    public AleartService(Notifier notifier)
    {
        this.notifier = notifier;

    }
    public void AlertUser(String message)
    {
        notifier.send(message);
    }


}
