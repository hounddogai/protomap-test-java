package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One capped allocation threshold, with what the planners need to act on it. */
public final class CappedAllocationThreshold {
    private String code;
    private String name;
    private int attempts;
    private final Map<String, String> attributes;
    private final boolean visible;
    private CappedAllocationThresholdStatus status;

    public CappedAllocationThreshold(
            String code,
            String name,
            int attempts,
            Map<String, String> attributes,
            boolean visible,
            CappedAllocationThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.attributes = attributes;
        this.visible = visible;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isVisible() {
        return visible;
    }

    public CappedAllocationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAllocationThresholdStatus status) {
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

    public boolean canMoveTo(CappedAllocationThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CappedAllocationThresholdStatus.ACTIVE || next == CappedAllocationThresholdStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == CappedAllocationThresholdStatus.ACTIVE || next == CappedAllocationThresholdStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CappedAllocationThresholdStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CappedAllocationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped allocation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped allocation threshold", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public CappedAllocationThreshold copy() {
        return new CappedAllocationThreshold(code, name, attempts, attributes, visible, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
