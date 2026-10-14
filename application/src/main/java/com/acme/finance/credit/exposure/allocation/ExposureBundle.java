package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;

/** A exposure bundle as the exposure team keeps it. */
public final class ExposureBundle {
    private String code;
    private final String title;
    private final double cost;
    private final boolean visible;
    private final String segment;
    private String country;
    private final int durationMinutes;
    private final String checksum;
    private final String phone;
    private final double score;
    private ExposureBundleStatus status;

    public ExposureBundle(
            String code,
            String title,
            double cost,
            boolean visible,
            String segment,
            String country,
            int durationMinutes,
            String checksum,
            String phone,
            double score,
            ExposureBundleStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.visible = visible;
        this.segment = segment;
        this.country = country;
        this.durationMinutes = durationMinutes;
        this.checksum = checksum;
        this.phone = phone;
        this.score = score;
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

    public double getCost() {
        return cost;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSegment() {
        return segment;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getPhone() {
        return phone;
    }

    public double getScore() {
        return score;
    }

    public ExposureBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ExposureBundleStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round(cost * score * 100.0) / 100.0;
    }

    public ExposureBundle copy() {
        return new ExposureBundle(
                code,
                title,
                cost,
                visible,
                segment,
                country,
                durationMinutes,
                checksum,
                phone,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
