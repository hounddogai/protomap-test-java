package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;

/** The record of a accrual preference and its current status. */
public final class AccrualPreference {
    private final String code;
    private String title;
    private int startsAt;
    private int attempts;
    private final String label;
    private String name;
    private AccrualPreferenceStatus status;

    public AccrualPreference(
            String code,
            String title,
            int startsAt,
            int attempts,
            String label,
            String name,
            AccrualPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.attempts = attempts;
        this.label = label;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AccrualPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualPreferenceStatus status) {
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

    public boolean canMoveTo(AccrualPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                return next == AccrualPreferenceStatus.QUEUED || next == AccrualPreferenceStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AccrualPreferenceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AccrualPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) startsAt + (double) attempts) * 100.0) / 100.0;
    }

    public AccrualPreference copy() {
        return new AccrualPreference(code, title, startsAt, attempts, label, name, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
