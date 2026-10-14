package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;

/** A regional bank statement quota as the bank statement team keeps it. */
public final class RegionalBankStatementQuota {
    private final String code;
    private final String title;
    private double amount;
    private final String label;
    private String channel;
    private final String currency;
    private int capacity;
    private RegionalBankStatementQuotaStatus status;

    public RegionalBankStatementQuota(
            String code,
            String title,
            double amount,
            String label,
            String channel,
            String currency,
            int capacity,
            RegionalBankStatementQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.label = label;
        this.channel = channel;
        this.currency = currency;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCurrency() {
        return currency;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public RegionalBankStatementQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalBankStatementQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalBankStatementQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RegionalBankStatementQuotaStatus.PENDING || next == RegionalBankStatementQuotaStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RegionalBankStatementQuotaStatus.SUSPENDED || next == RegionalBankStatementQuotaStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RegionalBankStatementQuotaStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalBankStatementQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional bank statement quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional bank statement quota", code);
    }

    public double projectedTotal() {
        return Math.round(((double) capacity + amount) * 100.0) / 100.0;
    }

    public RegionalBankStatementQuota copy() {
        return new RegionalBankStatementQuota(code, title, amount, label, channel, currency, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
