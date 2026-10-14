package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;

/** One cash position request, with what the planners need to act on it. */
public final class CashPositionRequest {
    private final String code;
    private final String title;
    private final String checksum;
    private final String contactEmail;
    private final int batchSize;
    private CashPositionRequestStatus status;

    public CashPositionRequest(
            String code,
            String title,
            String checksum,
            String contactEmail,
            int batchSize,
            CashPositionRequestStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.contactEmail = contactEmail;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public CashPositionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionRequestStatus status) {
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

    public boolean canMoveTo(CashPositionRequestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CashPositionRequestStatus.GRANTED || next == CashPositionRequestStatus.REVOKED;
            }
            case GRANTED -> {
                return next == CashPositionRequestStatus.REVOKED || next == CashPositionRequestStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CashPositionRequestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public CashPositionRequest copy() {
        return new CashPositionRequest(code, title, checksum, contactEmail, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
