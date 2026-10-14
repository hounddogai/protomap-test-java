package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;

/** A global credit line target as the credit line team keeps it. */
public final class GlobalCreditLineTarget {
    private final String code;
    private final String title;
    private final String category;
    private final String channel;
    private final String ledgerCode;
    private final double taxRate;
    private final double weight;
    private GlobalCreditLineTargetStatus status;

    public GlobalCreditLineTarget(
            String code,
            String title,
            String category,
            String channel,
            String ledgerCode,
            double taxRate,
            double weight,
            GlobalCreditLineTargetStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.channel = channel;
        this.ledgerCode = ledgerCode;
        this.taxRate = taxRate;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getChannel() {
        return channel;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public GlobalCreditLineTargetStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCreditLineTargetStatus status) {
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

    public boolean canMoveTo(GlobalCreditLineTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalCreditLineTargetStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == GlobalCreditLineTargetStatus.REVOKED || next == GlobalCreditLineTargetStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == GlobalCreditLineTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalCreditLineTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global credit line target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global credit line target", code);
    }

    public double weightedValue() {
        return Math.round((weight - taxRate) * 100.0) / 100.0;
    }

    public GlobalCreditLineTarget copy() {
        return new GlobalCreditLineTarget(code, title, category, channel, ledgerCode, taxRate, weight, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
