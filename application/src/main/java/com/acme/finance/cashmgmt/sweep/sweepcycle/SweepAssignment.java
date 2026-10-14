package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A sweep assignment as the sweep team keeps it. */
public final class SweepAssignment {
    private final String code;
    private final String title;
    private final String costCenter;
    private final List<String> tags;
    private final double ratio;
    private final int valueDate;
    private final String unit;
    private final boolean pinned;
    private final double approvalLimit;
    private SweepAssignmentStatus status;

    public SweepAssignment(
            String code,
            String title,
            String costCenter,
            List<String> tags,
            double ratio,
            int valueDate,
            String unit,
            boolean pinned,
            double approvalLimit,
            SweepAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.tags = tags;
        this.ratio = ratio;
        this.valueDate = valueDate;
        this.unit = unit;
        this.pinned = pinned;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getRatio() {
        return ratio;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public SweepAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(SweepAssignmentStatus status) {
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

    public boolean canMoveTo(SweepAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == SweepAssignmentStatus.RUNNING || next == SweepAssignmentStatus.FAILED;
            }
            case QUEUED -> {
                return next == SweepAssignmentStatus.RUNNING || next == SweepAssignmentStatus.FAILED;
            }
            case RUNNING -> {
                return next == SweepAssignmentStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round((approvalLimit - (double) valueDate) * 100.0) / 100.0;
    }

    public SweepAssignment copy() {
        return new SweepAssignment(
                code,
                title,
                costCenter,
                tags,
                ratio,
                valueDate,
                unit,
                pinned,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
