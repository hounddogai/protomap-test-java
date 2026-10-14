package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;

/** One weighted journal preference, with what the planners need to act on it. */
public final class WeightedJournalPreference {
    private String code;
    private String name;
    private final int windowDays;
    private final boolean active;
    private int sequence;
    private int tenorDays;
    private WeightedJournalPreferenceStatus status;

    public WeightedJournalPreference(
            String code,
            String name,
            int windowDays,
            boolean active,
            int sequence,
            int tenorDays,
            WeightedJournalPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.active = active;
        this.sequence = sequence;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isActive() {
        return active;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public WeightedJournalPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedJournalPreferenceStatus status) {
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

    public boolean canMoveTo(WeightedJournalPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedJournalPreferenceStatus.QUEUED || next == WeightedJournalPreferenceStatus.FAILED;
            }
            case QUEUED -> {
                return next == WeightedJournalPreferenceStatus.RUNNING || next == WeightedJournalPreferenceStatus.DONE;
            }
            case RUNNING -> {
                return next == WeightedJournalPreferenceStatus.DONE || next == WeightedJournalPreferenceStatus.FAILED;
            }
            case DONE -> {
                return next == WeightedJournalPreferenceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedJournalPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted journal preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round((double) tenorDays * (double) sequence * 100.0) / 100.0;
    }

    public WeightedJournalPreference copy() {
        return new WeightedJournalPreference(code, name, windowDays, active, sequence, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
