package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.text.Text;

/** The record of a fund audit and its current status. */
public final class FundAudit {
    private final String code;
    private final String name;
    private final double budget;
    private String source;
    private final boolean archived;
    private int startsAt;
    private String description;
    private final double amount;
    private FundAuditStatus status;

    public FundAudit(
            String code,
            String name,
            double budget,
            String source,
            boolean archived,
            int startsAt,
            String description,
            double amount,
            FundAuditStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.source = source;
        this.archived = archived;
        this.startsAt = startsAt;
        this.description = description;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public FundAuditStatus getStatus() {
        return status;
    }

    public void setStatus(FundAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundAuditStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == FundAuditStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FundAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fund audit", code);
    }

    public double adjustedLoad() {
        return Math.round(budget * (double) startsAt * 100.0) / 100.0;
    }

    public FundAudit copy() {
        return new FundAudit(code, name, budget, source, archived, startsAt, description, amount, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
