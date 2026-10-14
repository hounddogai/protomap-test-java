package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.text.Text;

/** One schedule template, with what the planners need to act on it. */
public final class ScheduleTemplate {
    private final String code;
    private final String title;
    private final int attempts;
    private final String glAccount;
    private double minimum;
    private int expiresAt;
    private final int endsAt;
    private final int updatedAt;
    private ScheduleTemplateStatus status;

    public ScheduleTemplate(
            String code,
            String title,
            int attempts,
            String glAccount,
            double minimum,
            int expiresAt,
            int endsAt,
            int updatedAt,
            ScheduleTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.glAccount = glAccount;
        this.minimum = minimum;
        this.expiresAt = expiresAt;
        this.endsAt = endsAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public ScheduleTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleTemplateStatus status) {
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

    public boolean canMoveTo(ScheduleTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduleTemplateStatus.VALIDATED || next == ScheduleTemplateStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(ScheduleTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedExposure() {
        return Math.round(minimum * (double) endsAt * 100.0) / 100.0;
    }

    public ScheduleTemplate copy() {
        return new ScheduleTemplate(code, title, attempts, glAccount, minimum, expiresAt, endsAt, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
