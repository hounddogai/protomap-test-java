package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;

/** The record of a bank statement entry and its current status. */
public final class BankStatementEntry {
    private final String code;
    private String title;
    private final String channel;
    private final double fxRate;
    private final String currency;
    private int limit;
    private final String ownerId;
    private double margin;
    private int version;
    private final String contactEmail;
    private final String source;
    private BankStatementEntryStatus status;

    public BankStatementEntry(
            String code,
            String title,
            String channel,
            double fxRate,
            String currency,
            int limit,
            String ownerId,
            double margin,
            int version,
            String contactEmail,
            String source,
            BankStatementEntryStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.fxRate = fxRate;
        this.currency = currency;
        this.limit = limit;
        this.ownerId = ownerId;
        this.margin = margin;
        this.version = version;
        this.contactEmail = contactEmail;
        this.source = source;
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

    public String getChannel() {
        return channel;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getSource() {
        return source;
    }

    public BankStatementEntryStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementEntryStatus status) {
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

    public boolean canMoveTo(BankStatementEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BankStatementEntryStatus.ACTIVE || next == BankStatementEntryStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BankStatementEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) limit + margin) * 100.0) / 100.0;
    }

    public BankStatementEntry copy() {
        return new BankStatementEntry(
                code,
                title,
                channel,
                fxRate,
                currency,
                limit,
                ownerId,
                margin,
                version,
                contactEmail,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
