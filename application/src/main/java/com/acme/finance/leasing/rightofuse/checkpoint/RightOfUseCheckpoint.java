package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A right of use checkpoint. Its code is unique within a tenant. */
public final class RightOfUseCheckpoint {
    private final String code;
    private String label;
    private String description;
    private final List<String> tags;
    private final boolean active;
    private final double approvalLimit;
    private final double floorValue;
    private RightOfUseCheckpointStatus status;

    public RightOfUseCheckpoint(
            String code,
            String label,
            String description,
            List<String> tags,
            boolean active,
            double approvalLimit,
            double floorValue,
            RightOfUseCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.tags = tags;
        this.active = active;
        this.approvalLimit = approvalLimit;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isActive() {
        return active;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public RightOfUseCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RightOfUseCheckpointStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "right of use checkpoint", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round((floorValue - approvalLimit) * 100.0) / 100.0;
    }

    public RightOfUseCheckpoint copy() {
        return new RightOfUseCheckpoint(code, label, description, tags, active, approvalLimit, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
