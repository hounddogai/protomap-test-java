package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.text.Text;

/** A filing quota as the filing team keeps it. */
public final class FilingQuota {
    private String code;
    private final String title;
    private double budget;
    private final double amount;
    private final String locale;
    private final double score;
    private FilingQuotaStatus status;

    public FilingQuota(
            String code,
            String title,
            double budget,
            double amount,
            String locale,
            double score,
            FilingQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.amount = amount;
        this.locale = locale;
        this.score = score;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getAmount() {
        return amount;
    }

    public String getLocale() {
        return locale;
    }

    public double getScore() {
        return score;
    }

    public FilingQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(FilingQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == FilingQuotaStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FilingQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round((budget - amount) * 100.0) / 100.0;
    }

    public FilingQuota copy() {
        return new FilingQuota(code, title, budget, amount, locale, score, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
