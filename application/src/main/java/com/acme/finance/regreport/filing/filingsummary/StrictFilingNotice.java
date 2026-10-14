package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.text.Text;

/** One strict filing notice, with what the planners need to act on it. */
public final class StrictFilingNotice {
    private final String code;
    private String title;
    private final int durationMinutes;
    private double score;
    private int createdAt;
    private final String invoiceRef;
    private final String locale;
    private final String ledgerCode;
    private StrictFilingNoticeStatus status;

    public StrictFilingNotice(
            String code,
            String title,
            int durationMinutes,
            double score,
            int createdAt,
            String invoiceRef,
            String locale,
            String ledgerCode,
            StrictFilingNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.score = score;
        this.createdAt = createdAt;
        this.invoiceRef = invoiceRef;
        this.locale = locale;
        this.ledgerCode = ledgerCode;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getLocale() {
        return locale;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public StrictFilingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(StrictFilingNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictFilingNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictFilingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict filing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netVolume() {
        return Math.round((score - (double) createdAt) * 100.0) / 100.0;
    }

    public StrictFilingNotice copy() {
        return new StrictFilingNotice(
                code,
                title,
                durationMinutes,
                score,
                createdAt,
                invoiceRef,
                locale,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
