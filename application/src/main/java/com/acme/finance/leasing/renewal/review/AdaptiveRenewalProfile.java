package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.text.Text;

/** A adaptive renewal profile. Its code is unique within a tenant. */
public final class AdaptiveRenewalProfile {
    private final String code;
    private final String title;
    private final String locale;
    private final double floorValue;
    private int endsAt;
    private final boolean archived;
    private final double taxRate;
    private final double interestRate;
    private AdaptiveRenewalProfileStatus status;

    public AdaptiveRenewalProfile(
            String code,
            String title,
            String locale,
            double floorValue,
            int endsAt,
            boolean archived,
            double taxRate,
            double interestRate,
            AdaptiveRenewalProfileStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.floorValue = floorValue;
        this.endsAt = endsAt;
        this.archived = archived;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public AdaptiveRenewalProfileStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRenewalProfileStatus status) {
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

    public boolean canMoveTo(AdaptiveRenewalProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptiveRenewalProfileStatus.APPROVED || next == AdaptiveRenewalProfileStatus.REJECTED;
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

    public void moveTo(AdaptiveRenewalProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive renewal profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedLoad() {
        return Math.round(floorValue * (double) endsAt * 100.0) / 100.0;
    }

    public AdaptiveRenewalProfile copy() {
        return new AdaptiveRenewalProfile(
                code,
                title,
                locale,
                floorValue,
                endsAt,
                archived,
                taxRate,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
