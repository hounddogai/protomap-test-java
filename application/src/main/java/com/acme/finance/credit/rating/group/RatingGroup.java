package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.text.Text;

/** One rating group, with what the planners need to act on it. */
public final class RatingGroup {
    private String code;
    private final String title;
    private String contactEmail;
    private final String glAccount;
    private int windowDays;
    private double floorValue;
    private final double taxRate;
    private final String unit;
    private final int valueDate;
    private RatingGroupStatus status;

    public RatingGroup(
            String code,
            String title,
            String contactEmail,
            String glAccount,
            int windowDays,
            double floorValue,
            double taxRate,
            String unit,
            int valueDate,
            RatingGroupStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.glAccount = glAccount;
        this.windowDays = windowDays;
        this.floorValue = floorValue;
        this.taxRate = taxRate;
        this.unit = unit;
        this.valueDate = valueDate;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getUnit() {
        return unit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public RatingGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RatingGroupStatus status) {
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

    public boolean canMoveTo(RatingGroupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RatingGroupStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RatingGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RatingGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(((double) windowDays + taxRate) * 100.0) / 100.0;
    }

    public RatingGroup copy() {
        return new RatingGroup(
                code,
                title,
                contactEmail,
                glAccount,
                windowDays,
                floorValue,
                taxRate,
                unit,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
