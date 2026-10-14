package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive headcount plan batch and its current status. */
public final class AdaptiveHeadcountPlanBatch {
    private final String code;
    private final String label;
    private final String source;
    private int revision;
    private final boolean pinned;
    private final int valueDate;
    private final int sequence;
    private AdaptiveHeadcountPlanBatchStatus status;

    public AdaptiveHeadcountPlanBatch(
            String code,
            String label,
            String source,
            int revision,
            boolean pinned,
            int valueDate,
            int sequence,
            AdaptiveHeadcountPlanBatchStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.revision = revision;
        this.pinned = pinned;
        this.valueDate = valueDate;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getSequence() {
        return sequence;
    }

    public AdaptiveHeadcountPlanBatchStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveHeadcountPlanBatchStatus status) {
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

    public boolean canMoveTo(AdaptiveHeadcountPlanBatchStatus next) {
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
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AdaptiveHeadcountPlanBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive headcount plan batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive headcount plan batch", code);
    }

    public double adjustedLoad() {
        return Math.round((double) valueDate * (double) sequence * 100.0) / 100.0;
    }

    public AdaptiveHeadcountPlanBatch copy() {
        return new AdaptiveHeadcountPlanBatch(code, label, source, revision, pinned, valueDate, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
