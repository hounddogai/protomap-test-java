package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One fallback allocation override, with what the planners need to act on it. */
public final class FallbackAllocationOverride {
    private final String code;
    private final String label;
    private final List<String> tags;
    private final String description;
    private final String ownerId;
    private final int quantity;
    private FallbackAllocationOverrideStatus status;

    public FallbackAllocationOverride(
            String code,
            String label,
            List<String> tags,
            String description,
            String ownerId,
            int quantity,
            FallbackAllocationOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.description = description;
        this.ownerId = ownerId;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public FallbackAllocationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackAllocationOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackAllocationOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == FallbackAllocationOverrideStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackAllocationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback allocation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback allocation override", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public FallbackAllocationOverride copy() {
        return new FallbackAllocationOverride(code, label, tags, description, ownerId, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
