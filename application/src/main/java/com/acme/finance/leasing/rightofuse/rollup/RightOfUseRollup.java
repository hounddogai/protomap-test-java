package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.text.Text;

/** One right of use rollup, with what the planners need to act on it. */
public final class RightOfUseRollup {
    private String code;
    private String label;
    private final String entityCode;
    private final double margin;
    private final int batchSize;
    private int revision;
    private String source;
    private final int windowDays;
    private final double ratio;
    private final double rate;
    private final String notes;
    private RightOfUseRollupStatus status;

    public RightOfUseRollup(
            String code,
            String label,
            String entityCode,
            double margin,
            int batchSize,
            int revision,
            String source,
            int windowDays,
            double ratio,
            double rate,
            String notes,
            RightOfUseRollupStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.margin = margin;
        this.batchSize = batchSize;
        this.revision = revision;
        this.source = source;
        this.windowDays = windowDays;
        this.ratio = ratio;
        this.rate = rate;
        this.notes = notes;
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

    public String getEntityCode() {
        return entityCode;
    }

    public double getMargin() {
        return margin;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getRatio() {
        return ratio;
    }

    public double getRate() {
        return rate;
    }

    public String getNotes() {
        return notes;
    }

    public RightOfUseRollupStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RightOfUseRollupStatus.WARMING;
            }
            case WARMING -> {
                return next == RightOfUseRollupStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RightOfUseRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round((double) windowDays * (double) revision * 100.0) / 100.0;
    }

    public RightOfUseRollup copy() {
        return new RightOfUseRollup(
                code,
                label,
                entityCode,
                margin,
                batchSize,
                revision,
                source,
                windowDays,
                ratio,
                rate,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
