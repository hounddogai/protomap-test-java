package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.text.Text;

/** A batched forecast exception. Its code is unique within a tenant. */
public final class BatchedForecastException {
    private final String code;
    private String name;
    private String region;
    private int startsAt;
    private String checksum;
    private final String segment;
    private final String phone;
    private double discount;
    private BatchedForecastExceptionStatus status;

    public BatchedForecastException(
            String code,
            String name,
            String region,
            int startsAt,
            String checksum,
            String segment,
            String phone,
            double discount,
            BatchedForecastExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.startsAt = startsAt;
        this.checksum = checksum;
        this.segment = segment;
        this.phone = phone;
        this.discount = discount;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getSegment() {
        return segment;
    }

    public String getPhone() {
        return phone;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public BatchedForecastExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedForecastExceptionStatus status) {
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

    public boolean canMoveTo(BatchedForecastExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedForecastExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched forecast exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched forecast exception", code);
    }

    public double adjustedVolume() {
        return Math.round(discount * (double) startsAt * 100.0) / 100.0;
    }

    public BatchedForecastException copy() {
        return new BatchedForecastException(code, name, region, startsAt, checksum, segment, phone, discount, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
