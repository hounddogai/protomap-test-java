package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;

/** The record of a amortization rule and its current status. */
public final class AmortizationRule {
    private final String code;
    private final String title;
    private int expiresAt;
    private final String contactEmail;
    private final int startsAt;
    private final double fxRate;
    private final int createdAt;
    private AmortizationRuleStatus status;

    public AmortizationRule(
            String code,
            String title,
            int expiresAt,
            String contactEmail,
            int startsAt,
            double fxRate,
            int createdAt,
            AmortizationRuleStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.contactEmail = contactEmail;
        this.startsAt = startsAt;
        this.fxRate = fxRate;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public AmortizationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationRuleStatus status) {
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

    public boolean canMoveTo(AmortizationRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AmortizationRuleStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(AmortizationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) expiresAt + fxRate) * 100.0) / 100.0;
    }

    public AmortizationRule copy() {
        return new AmortizationRule(code, title, expiresAt, contactEmail, startsAt, fxRate, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
