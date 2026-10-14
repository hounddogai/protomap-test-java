package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.text.Text;

/** A regional renewal notice. Its code is unique within a tenant. */
public final class RegionalRenewalNotice {
    private final String code;
    private final String title;
    private final String phone;
    private final String description;
    private final boolean approved;
    private int endsAt;
    private final double fxRate;
    private final int batchSize;
    private final String segment;
    private RegionalRenewalNoticeStatus status;

    public RegionalRenewalNotice(
            String code,
            String title,
            String phone,
            String description,
            boolean approved,
            int endsAt,
            double fxRate,
            int batchSize,
            String segment,
            RegionalRenewalNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.description = description;
        this.approved = approved;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.batchSize = batchSize;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescription() {
        return description;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getSegment() {
        return segment;
    }

    public RegionalRenewalNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalRenewalNoticeStatus status) {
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

    public boolean canMoveTo(RegionalRenewalNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == RegionalRenewalNoticeStatus.DONE;
            }
            case DONE -> {
                return next == RegionalRenewalNoticeStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalRenewalNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional renewal notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) batchSize - (double) endsAt) * 100.0) / 100.0;
    }

    public RegionalRenewalNotice copy() {
        return new RegionalRenewalNotice(
                code,
                title,
                phone,
                description,
                approved,
                endsAt,
                fxRate,
                batchSize,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
