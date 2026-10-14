package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.text.Text;

/** A strict submission checkpoint as the submission team keeps it. */
public final class StrictSubmissionCheckpoint {
    private final String code;
    private final String title;
    private final double principal;
    private final double margin;
    private final int tenorDays;
    private StrictSubmissionCheckpointStatus status;

    public StrictSubmissionCheckpoint(
            String code,
            String title,
            double principal,
            double margin,
            int tenorDays,
            StrictSubmissionCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.margin = margin;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMargin() {
        return margin;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public StrictSubmissionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSubmissionCheckpointStatus status) {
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

    public boolean canMoveTo(StrictSubmissionCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictSubmissionCheckpointStatus.PUBLISHED || next == StrictSubmissionCheckpointStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == StrictSubmissionCheckpointStatus.PUBLISHED || next == StrictSubmissionCheckpointStatus.RETIRED;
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

    public void moveTo(StrictSubmissionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict submission checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(((double) tenorDays - principal) * 100.0) / 100.0;
    }

    public StrictSubmissionCheckpoint copy() {
        return new StrictSubmissionCheckpoint(code, title, principal, margin, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
