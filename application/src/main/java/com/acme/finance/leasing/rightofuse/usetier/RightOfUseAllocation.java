package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One right of use allocation, with what the planners need to act on it. */
public final class RightOfUseAllocation {
    private final String code;
    private final String title;
    private final Map<String, String> attributes;
    private final boolean approved;
    private final double minimum;
    private RightOfUseAllocationStatus status;

    public RightOfUseAllocation(
            String code,
            String title,
            Map<String, String> attributes,
            boolean approved,
            double minimum,
            RightOfUseAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.approved = approved;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getMinimum() {
        return minimum;
    }

    public RightOfUseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseAllocationStatus status) {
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

    public boolean canMoveTo(RightOfUseAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RightOfUseAllocationStatus.ACTIVE || next == RightOfUseAllocationStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RightOfUseAllocationStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RightOfUseAllocationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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
        return minimum;
    }

    public RightOfUseAllocation copy() {
        return new RightOfUseAllocation(code, title, attributes, approved, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
