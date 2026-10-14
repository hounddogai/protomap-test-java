package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a legacy covenant score and its current status. */
public final class LegacyCovenantScore {
    private final String code;
    private String name;
    private int priority;
    private final String locale;
    private final String notes;
    private int tenorDays;
    private final String category;
    private final double budget;
    private LegacyCovenantScoreStatus status;

    public LegacyCovenantScore(
            String code,
            String name,
            int priority,
            String locale,
            String notes,
            int tenorDays,
            String category,
            double budget,
            LegacyCovenantScoreStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.locale = locale;
        this.notes = notes;
        this.tenorDays = tenorDays;
        this.category = category;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getLocale() {
        return locale;
    }

    public String getNotes() {
        return notes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getCategory() {
        return category;
    }

    public double getBudget() {
        return budget;
    }

    public LegacyCovenantScoreStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCovenantScoreStatus status) {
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

    public boolean canMoveTo(LegacyCovenantScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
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
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LegacyCovenantScoreStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCovenantScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy covenant score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy covenant score", code);
    }

    public double projectedExposure() {
        return Math.round((double) tenorDays * (double) priority * 100.0) / 100.0;
    }

    public LegacyCovenantScore copy() {
        return new LegacyCovenantScore(code, name, priority, locale, notes, tenorDays, category, budget, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
