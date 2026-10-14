package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.text.Text;

/** A journal audit as the journal team keeps it. */
public final class JournalAudit {
    private final String code;
    private final String title;
    private final String ledgerCode;
    private final String currency;
    private int endsAt;
    private final double budget;
    private final int createdAt;
    private JournalAuditStatus status;

    public JournalAudit(
            String code,
            String title,
            String ledgerCode,
            String currency,
            int endsAt,
            double budget,
            int createdAt,
            JournalAuditStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.currency = currency;
        this.endsAt = endsAt;
        this.budget = budget;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCurrency() {
        return currency;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getBudget() {
        return budget;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public JournalAuditStatus getStatus() {
        return status;
    }

    public void setStatus(JournalAuditStatus status) {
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

    public boolean canMoveTo(JournalAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == JournalAuditStatus.SUSPENDED;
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

    public void moveTo(JournalAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "journal audit", code);
    }

    public double projectedVolume() {
        return Math.round(((double) endsAt - budget) * 100.0) / 100.0;
    }

    public JournalAudit copy() {
        return new JournalAudit(code, title, ledgerCode, currency, endsAt, budget, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
