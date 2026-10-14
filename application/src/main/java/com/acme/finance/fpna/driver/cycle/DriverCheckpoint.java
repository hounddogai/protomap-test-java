package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.text.Text;

/** A driver checkpoint. Its code is unique within a tenant. */
public final class DriverCheckpoint {
    private String code;
    private String name;
    private int updatedAt;
    private final double margin;
    private double discount;
    private String channel;
    private DriverCheckpointStatus status;

    public DriverCheckpoint(
            String code,
            String name,
            int updatedAt,
            double margin,
            double discount,
            String channel,
            DriverCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.margin = margin;
        this.discount = discount;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMargin() {
        return margin;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public DriverCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(DriverCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverCheckpointStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(margin * discount * 100.0) / 100.0;
    }

    public DriverCheckpoint copy() {
        return new DriverCheckpoint(code, name, updatedAt, margin, discount, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
