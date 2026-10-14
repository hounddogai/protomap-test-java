package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.text.Text;

/** One rating record, with what the planners need to act on it. */
public final class RatingRecord {
    private final String code;
    private final String title;
    private final double ratio;
    private final double amount;
    private final String country;
    private final int quantity;
    private final String phone;
    private final double floorValue;
    private RatingRecordStatus status;

    public RatingRecord(
            String code,
            String title,
            double ratio,
            double amount,
            String country,
            int quantity,
            String phone,
            double floorValue,
            RatingRecordStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.amount = amount;
        this.country = country;
        this.quantity = quantity;
        this.phone = phone;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public double getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getPhone() {
        return phone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public RatingRecordStatus getStatus() {
        return status;
    }

    public void setStatus(RatingRecordStatus status) {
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

    public boolean canMoveTo(RatingRecordStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == RatingRecordStatus.DONE;
            }
            case DONE -> {
                return next == RatingRecordStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RatingRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) quantity + ratio) * 100.0) / 100.0;
    }

    public RatingRecord copy() {
        return new RatingRecord(code, title, ratio, amount, country, quantity, phone, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
