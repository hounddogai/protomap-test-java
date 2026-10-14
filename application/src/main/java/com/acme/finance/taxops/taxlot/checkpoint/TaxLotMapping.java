package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.text.Text;

/** One tax lot mapping, with what the planners need to act on it. */
public final class TaxLotMapping {
    private String code;
    private final String label;
    private String source;
    private int createdAt;
    private int updatedAt;
    private final String contactEmail;
    private final String segment;
    private int expiresAt;
    private final boolean approved;
    private final double threshold;
    private final String ledgerCode;
    private TaxLotMappingStatus status;

    public TaxLotMapping(
            String code,
            String label,
            String source,
            int createdAt,
            int updatedAt,
            String contactEmail,
            String segment,
            int expiresAt,
            boolean approved,
            double threshold,
            String ledgerCode,
            TaxLotMappingStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.contactEmail = contactEmail;
        this.segment = segment;
        this.expiresAt = expiresAt;
        this.approved = approved;
        this.threshold = threshold;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getSegment() {
        return segment;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public TaxLotMappingStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotMappingStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedTotal() {
        return Math.round(threshold * (double) expiresAt * 100.0) / 100.0;
    }

    public TaxLotMapping copy() {
        return new TaxLotMapping(
                code,
                label,
                source,
                createdAt,
                updatedAt,
                contactEmail,
                segment,
                expiresAt,
                approved,
                threshold,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
