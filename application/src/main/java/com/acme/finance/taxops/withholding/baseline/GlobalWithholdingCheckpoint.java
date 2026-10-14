package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;

/** One global withholding checkpoint, with what the planners need to act on it. */
public final class GlobalWithholdingCheckpoint {
    private String code;
    private String title;
    private final int graceDays;
    private double margin;
    private final boolean archived;
    private final String segment;
    private GlobalWithholdingCheckpointStatus status;

    public GlobalWithholdingCheckpoint(
            String code,
            String title,
            int graceDays,
            double margin,
            boolean archived,
            String segment,
            GlobalWithholdingCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.margin = margin;
        this.archived = archived;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSegment() {
        return segment;
    }

    public GlobalWithholdingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalWithholdingCheckpointStatus status) {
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

    public boolean canMoveTo(GlobalWithholdingCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == GlobalWithholdingCheckpointStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalWithholdingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global withholding checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedExposure() {
        return Math.round((double) graceDays * margin * 100.0) / 100.0;
    }

    public GlobalWithholdingCheckpoint copy() {
        return new GlobalWithholdingCheckpoint(code, title, graceDays, margin, archived, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
