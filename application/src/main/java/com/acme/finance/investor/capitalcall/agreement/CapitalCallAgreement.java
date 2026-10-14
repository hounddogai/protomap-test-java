package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.text.Text;

/** A capital call agreement. Its code is unique within a tenant. */
public final class CapitalCallAgreement {
    private final String code;
    private final String name;
    private int startsAt;
    private final String summary;
    private final double floorValue;
    private final String country;
    private int revision;
    private final boolean approved;
    private final String contactEmail;
    private final int batchSize;
    private final int updatedAt;
    private CapitalCallAgreementStatus status;

    public CapitalCallAgreement(
            String code,
            String name,
            int startsAt,
            String summary,
            double floorValue,
            String country,
            int revision,
            boolean approved,
            String contactEmail,
            int batchSize,
            int updatedAt,
            CapitalCallAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.summary = summary;
        this.floorValue = floorValue;
        this.country = country;
        this.revision = revision;
        this.approved = approved;
        this.contactEmail = contactEmail;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getSummary() {
        return summary;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCountry() {
        return country;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public CapitalCallAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CapitalCallAgreementStatus.WARMING || next == CapitalCallAgreementStatus.DRAINING;
            }
            case WARMING -> {
                return next == CapitalCallAgreementStatus.DRAINING || next == CapitalCallAgreementStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CapitalCallAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "capital call agreement", code);
    }

    public double weightedVolume() {
        return Math.round(((double) updatedAt + (double) revision) * 100.0) / 100.0;
    }

    public CapitalCallAgreement copy() {
        return new CapitalCallAgreement(
                code,
                name,
                startsAt,
                summary,
                floorValue,
                country,
                revision,
                approved,
                contactEmail,
                batchSize,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
