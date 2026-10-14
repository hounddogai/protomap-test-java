package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;

/** The record of a manual credit line group and its current status. */
public final class ManualCreditLineGroup {
    private final String code;
    private String name;
    private String region;
    private String checksum;
    private final String unit;
    private int startsAt;
    private final int quantity;
    private double rate;
    private final String externalRef;
    private int revision;
    private final String ownerId;
    private ManualCreditLineGroupStatus status;

    public ManualCreditLineGroup(
            String code,
            String name,
            String region,
            String checksum,
            String unit,
            int startsAt,
            int quantity,
            double rate,
            String externalRef,
            int revision,
            String ownerId,
            ManualCreditLineGroupStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.checksum = checksum;
        this.unit = unit;
        this.startsAt = startsAt;
        this.quantity = quantity;
        this.rate = rate;
        this.externalRef = externalRef;
        this.revision = revision;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getUnit() {
        return unit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ManualCreditLineGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCreditLineGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualCreditLineGroupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ManualCreditLineGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualCreditLineGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual credit line group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round((rate + (double) quantity) * 100.0) / 100.0;
    }

    public ManualCreditLineGroup copy() {
        return new ManualCreditLineGroup(
                code,
                name,
                region,
                checksum,
                unit,
                startsAt,
                quantity,
                rate,
                externalRef,
                revision,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
