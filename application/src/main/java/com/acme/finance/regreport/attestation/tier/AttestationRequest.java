package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.text.Text;

/** One attestation request, with what the planners need to act on it. */
public final class AttestationRequest {
    private String code;
    private String title;
    private final double budget;
    private final String ledgerCode;
    private String category;
    private final boolean archived;
    private final String timezone;
    private final int batchSize;
    private AttestationRequestStatus status;

    public AttestationRequest(
            String code,
            String title,
            double budget,
            String ledgerCode,
            String category,
            boolean archived,
            String timezone,
            int batchSize,
            AttestationRequestStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.ledgerCode = ledgerCode;
        this.category = category;
        this.archived = archived;
        this.timezone = timezone;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public AttestationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationRequestStatus status) {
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

    public boolean canMoveTo(AttestationRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AttestationRequestStatus.APPROVED;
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

    public void moveTo(AttestationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round(((double) batchSize + budget) * 100.0) / 100.0;
    }

    public AttestationRequest copy() {
        return new AttestationRequest(code, title, budget, ledgerCode, category, archived, timezone, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
