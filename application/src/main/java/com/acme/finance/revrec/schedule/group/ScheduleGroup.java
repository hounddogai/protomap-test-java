package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a schedule group and its current status. */
public final class ScheduleGroup {
    private String code;
    private final String label;
    private String externalRef;
    private final double ratio;
    private int revision;
    private final List<String> tags;
    private final double approvalLimit;
    private ScheduleGroupStatus status;

    public ScheduleGroup(
            String code,
            String label,
            String externalRef,
            double ratio,
            int revision,
            List<String> tags,
            double approvalLimit,
            ScheduleGroupStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.ratio = ratio;
        this.revision = revision;
        this.tags = tags;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getRatio() {
        return ratio;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ScheduleGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleGroupStatus status) {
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

    public boolean canMoveTo(ScheduleGroupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduleGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round((approvalLimit + (double) revision) * 100.0) / 100.0;
    }

    public ScheduleGroup copy() {
        return new ScheduleGroup(code, label, externalRef, ratio, revision, tags, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
