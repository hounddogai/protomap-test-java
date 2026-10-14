package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.text.Text;

/** The record of a journal quota and its current status. */
public final class JournalQuota {
    private final String code;
    private final String label;
    private final double score;
    private final String category;
    private final String fiscalPeriod;
    private final double cost;
    private final double principal;
    private final String externalRef;
    private final String channel;
    private int createdAt;
    private JournalQuotaStatus status;

    public JournalQuota(
            String code,
            String label,
            double score,
            String category,
            String fiscalPeriod,
            double cost,
            double principal,
            String externalRef,
            String channel,
            int createdAt,
            JournalQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.category = category;
        this.fiscalPeriod = fiscalPeriod;
        this.cost = cost;
        this.principal = principal;
        this.externalRef = externalRef;
        this.channel = channel;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public String getCategory() {
        return category;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getCost() {
        return cost;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getChannel() {
        return channel;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public JournalQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(JournalQuotaStatus status) {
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

    public boolean canMoveTo(JournalQuotaStatus next) {
        switch (status) {
            case CREATED -> {
                return next == JournalQuotaStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == JournalQuotaStatus.RETIRED;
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

    public void moveTo(JournalQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "journal quota", code);
    }

    public double adjustedLoad() {
        return Math.round((cost + principal) * 100.0) / 100.0;
    }

    public JournalQuota copy() {
        return new JournalQuota(
                code,
                label,
                score,
                category,
                fiscalPeriod,
                cost,
                principal,
                externalRef,
                channel,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
