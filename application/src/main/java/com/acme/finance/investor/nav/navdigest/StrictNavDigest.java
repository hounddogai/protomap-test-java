package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.text.Text;

/** The record of a strict nav digest and its current status. */
public final class StrictNavDigest {
    private String code;
    private String label;
    private final String ledgerCode;
    private String contactEmail;
    private final int valueDate;
    private final double discount;
    private final String region;
    private final double floorValue;
    private StrictNavDigestStatus status;

    public StrictNavDigest(
            String code,
            String label,
            String ledgerCode,
            String contactEmail,
            int valueDate,
            double discount,
            String region,
            double floorValue,
            StrictNavDigestStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.contactEmail = contactEmail;
        this.valueDate = valueDate;
        this.discount = discount;
        this.region = region;
        this.floorValue = floorValue;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getDiscount() {
        return discount;
    }

    public String getRegion() {
        return region;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public StrictNavDigestStatus getStatus() {
        return status;
    }

    public void setStatus(StrictNavDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictNavDigestStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictNavDigestStatus.QUEUED || next == StrictNavDigestStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == StrictNavDigestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictNavDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict nav digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) valueDate - discount) * 100.0) / 100.0;
    }

    public StrictNavDigest copy() {
        return new StrictNavDigest(
                code,
                label,
                ledgerCode,
                contactEmail,
                valueDate,
                discount,
                region,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
