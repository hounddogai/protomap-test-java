package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A allocation digest as the allocation team keeps it. */
public final class AllocationDigest {
    private String code;
    private String label;
    private final boolean approved;
    private String reviewer;
    private final int graceDays;
    private final int sequence;
    private final int valueDate;
    private final List<String> tags;
    private AllocationDigestStatus status;

    public AllocationDigest(
            String code,
            String label,
            boolean approved,
            String reviewer,
            int graceDays,
            int sequence,
            int valueDate,
            List<String> tags,
            AllocationDigestStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.sequence = sequence;
        this.valueDate = valueDate;
        this.tags = tags;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getSequence() {
        return sequence;
    }

    public int getValueDate() {
        return valueDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public AllocationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationDigestStatus status) {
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

    public boolean canMoveTo(AllocationDigestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AllocationDigestStatus.DONE || next == AllocationDigestStatus.FAILED;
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

    public void moveTo(AllocationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "allocation digest", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round(((double) sequence - (double) valueDate) * 100.0) / 100.0;
    }

    public AllocationDigest copy() {
        return new AllocationDigest(code, label, approved, reviewer, graceDays, sequence, valueDate, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
