package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A allocation adjustment. Its code is unique within a tenant. */
public final class AllocationAdjustment {
    private final String code;
    private String label;
    private String notes;
    private final String region;
    private final String locale;
    private final boolean approved;
    private final double score;
    private int revision;
    private final List<String> tags;
    private AllocationAdjustmentStatus status;

    public AllocationAdjustment(
            String code,
            String label,
            String notes,
            String region,
            String locale,
            boolean approved,
            double score,
            int revision,
            List<String> tags,
            AllocationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.region = region;
        this.locale = locale;
        this.approved = approved;
        this.score = score;
        this.revision = revision;
        this.tags = tags;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getRegion() {
        return region;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getScore() {
        return score;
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

    public AllocationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationAdjustmentStatus status) {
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

    public boolean canMoveTo(AllocationAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AllocationAdjustmentStatus.RUNNING || next == AllocationAdjustmentStatus.FAILED;
            }
            case RUNNING -> {
                return next == AllocationAdjustmentStatus.DONE;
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

    public void moveTo(AllocationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedValue() {
        return Math.round(score * (double) revision * 100.0) / 100.0;
    }

    public AllocationAdjustment copy() {
        return new AllocationAdjustment(code, label, notes, region, locale, approved, score, revision, tags, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
