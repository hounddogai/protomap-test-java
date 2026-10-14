package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a global allocation checkpoint and its current status. */
public final class GlobalAllocationCheckpoint {
    private final String code;
    private final String name;
    private int version;
    private String category;
    private final int quantity;
    private int endsAt;
    private String description;
    private GlobalAllocationCheckpointStatus status;

    public GlobalAllocationCheckpoint(
            String code,
            String name,
            int version,
            String category,
            int quantity,
            int endsAt,
            String description,
            GlobalAllocationCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.category = category;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public GlobalAllocationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAllocationCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalAllocationCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == GlobalAllocationCheckpointStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalAllocationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global allocation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((double) quantity * (double) version * 100.0) / 100.0;
    }

    public GlobalAllocationCheckpoint copy() {
        return new GlobalAllocationCheckpoint(code, name, version, category, quantity, endsAt, description, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
