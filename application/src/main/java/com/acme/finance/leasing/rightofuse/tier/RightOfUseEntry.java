package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;

/** A right of use entry as the right of use team keeps it. */
public final class RightOfUseEntry {
    private String code;
    private final String title;
    private double ratio;
    private String fiscalPeriod;
    private final double maximum;
    private final int bookingDate;
    private final String entityCode;
    private final String contactEmail;
    private double score;
    private final String region;
    private final boolean active;
    private RightOfUseEntryStatus status;

    public RightOfUseEntry(
            String code,
            String title,
            double ratio,
            String fiscalPeriod,
            double maximum,
            int bookingDate,
            String entityCode,
            String contactEmail,
            double score,
            String region,
            boolean active,
            RightOfUseEntryStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.fiscalPeriod = fiscalPeriod;
        this.maximum = maximum;
        this.bookingDate = bookingDate;
        this.entityCode = entityCode;
        this.contactEmail = contactEmail;
        this.score = score;
        this.region = region;
        this.active = active;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getRegion() {
        return region;
    }

    public boolean isActive() {
        return active;
    }

    public RightOfUseEntryStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseEntryStatus status) {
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

    public boolean canMoveTo(RightOfUseEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RightOfUseEntryStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RightOfUseEntryStatus.REVOKED || next == RightOfUseEntryStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RightOfUseEntryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((ratio - maximum) * 100.0) / 100.0;
    }

    public RightOfUseEntry copy() {
        return new RightOfUseEntry(
                code,
                title,
                ratio,
                fiscalPeriod,
                maximum,
                bookingDate,
                entityCode,
                contactEmail,
                score,
                region,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
