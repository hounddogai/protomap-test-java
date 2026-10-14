package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One limit breach mapping, with what the planners need to act on it. */
public final class LimitBreachMapping {
    private final String code;
    private final String name;
    private final double fxRate;
    private final int quantity;
    private final int capacity;
    private final String entityCode;
    private final String externalRef;
    private final String source;
    private final int attempts;
    private final List<String> tags;
    private final boolean active;
    private LimitBreachMappingStatus status;

    public LimitBreachMapping(
            String code,
            String name,
            double fxRate,
            int quantity,
            int capacity,
            String entityCode,
            String externalRef,
            String source,
            int attempts,
            List<String> tags,
            boolean active,
            LimitBreachMappingStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.quantity = quantity;
        this.capacity = capacity;
        this.entityCode = entityCode;
        this.externalRef = externalRef;
        this.source = source;
        this.attempts = attempts;
        this.tags = tags;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSource() {
        return source;
    }

    public int getAttempts() {
        return attempts;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isActive() {
        return active;
    }

    public LimitBreachMappingStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachMappingStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LimitBreachMappingStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LimitBreachMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round((double) quantity * (double) attempts * 100.0) / 100.0;
    }

    public LimitBreachMapping copy() {
        return new LimitBreachMapping(
                code,
                name,
                fxRate,
                quantity,
                capacity,
                entityCode,
                externalRef,
                source,
                attempts,
                tags,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
