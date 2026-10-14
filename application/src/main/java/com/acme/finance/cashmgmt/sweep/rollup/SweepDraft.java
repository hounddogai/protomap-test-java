package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.text.Text;

/** A sweep draft. Its code is unique within a tenant. */
public final class SweepDraft {
    private final String code;
    private final String title;
    private final String summary;
    private final int tenorDays;
    private final String timezone;
    private SweepDraftStatus status;

    public SweepDraft(
            String code,
            String title,
            String summary,
            int tenorDays,
            String timezone,
            SweepDraftStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public SweepDraftStatus getStatus() {
        return status;
    }

    public void setStatus(SweepDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepDraftStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SweepDraftStatus.RESOLVED || next == SweepDraftStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == SweepDraftStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SweepDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public SweepDraft copy() {
        return new SweepDraft(code, title, summary, tenorDays, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
