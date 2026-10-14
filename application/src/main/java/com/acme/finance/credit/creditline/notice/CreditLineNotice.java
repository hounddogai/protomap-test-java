package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.text.Text;

/** A credit line notice. Its code is unique within a tenant. */
public final class CreditLineNotice {
    private final String code;
    private final String title;
    private final String reviewer;
    private final double rate;
    private final String description;
    private final boolean pinned;
    private final int tenorDays;
    private final int retries;
    private final String counterparty;
    private CreditLineNoticeStatus status;

    public CreditLineNotice(
            String code,
            String title,
            String reviewer,
            double rate,
            String description,
            boolean pinned,
            int tenorDays,
            int retries,
            String counterparty,
            CreditLineNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.rate = rate;
        this.description = description;
        this.pinned = pinned;
        this.tenorDays = tenorDays;
        this.retries = retries;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRate() {
        return rate;
    }

    public String getDescription() {
        return description;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRetries() {
        return retries;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CreditLineNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineNoticeStatus status) {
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

    public boolean canMoveTo(CreditLineNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CreditLineNoticeStatus.SUSPENDED || next == CreditLineNoticeStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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

    public void moveTo(CreditLineNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netTotal() {
        return Math.round(((double) tenorDays + rate) * 100.0) / 100.0;
    }

    public CreditLineNotice copy() {
        return new CreditLineNotice(
                code,
                title,
                reviewer,
                rate,
                description,
                pinned,
                tenorDays,
                retries,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
