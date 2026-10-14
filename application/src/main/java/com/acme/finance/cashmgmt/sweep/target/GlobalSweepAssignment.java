package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;

/** A global sweep assignment. Its code is unique within a tenant. */
public final class GlobalSweepAssignment {
    private String code;
    private String title;
    private final String notes;
    private final int batchSize;
    private final String locale;
    private final String channel;
    private final double rate;
    private int durationMinutes;
    private GlobalSweepAssignmentStatus status;

    public GlobalSweepAssignment(
            String code,
            String title,
            String notes,
            int batchSize,
            String locale,
            String channel,
            double rate,
            int durationMinutes,
            GlobalSweepAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.batchSize = batchSize;
        this.locale = locale;
        this.channel = channel;
        this.rate = rate;
        this.durationMinutes = durationMinutes;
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

    public String getNotes() {
        return notes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLocale() {
        return locale;
    }

    public String getChannel() {
        return channel;
    }

    public double getRate() {
        return rate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public GlobalSweepAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSweepAssignmentStatus status) {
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

    public boolean canMoveTo(GlobalSweepAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == GlobalSweepAssignmentStatus.WITHDRAWN;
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
                return next == GlobalSweepAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalSweepAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global sweep assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) durationMinutes * (double) batchSize * 100.0) / 100.0;
    }

    public GlobalSweepAssignment copy() {
        return new GlobalSweepAssignment(code, title, notes, batchSize, locale, channel, rate, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
