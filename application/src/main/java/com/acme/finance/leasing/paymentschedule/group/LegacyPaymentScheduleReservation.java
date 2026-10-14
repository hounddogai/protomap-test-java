package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;

/** A legacy payment schedule reservation. Its code is unique within a tenant. */
public final class LegacyPaymentScheduleReservation {
    private final String code;
    private final String label;
    private final int tenorDays;
    private int revision;
    private final double cost;
    private final String entityCode;
    private final String locale;
    private final String timezone;
    private final String region;
    private final double ratio;
    private LegacyPaymentScheduleReservationStatus status;

    public LegacyPaymentScheduleReservation(
            String code,
            String label,
            int tenorDays,
            int revision,
            double cost,
            String entityCode,
            String locale,
            String timezone,
            String region,
            double ratio,
            LegacyPaymentScheduleReservationStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.revision = revision;
        this.cost = cost;
        this.entityCode = entityCode;
        this.locale = locale;
        this.timezone = timezone;
        this.region = region;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCost() {
        return cost;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getLocale() {
        return locale;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getRegion() {
        return region;
    }

    public double getRatio() {
        return ratio;
    }

    public LegacyPaymentScheduleReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPaymentScheduleReservationStatus status) {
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

    public boolean canMoveTo(LegacyPaymentScheduleReservationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LegacyPaymentScheduleReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyPaymentScheduleReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy payment schedule reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round((double) tenorDays * (double) revision * 100.0) / 100.0;
    }

    public LegacyPaymentScheduleReservation copy() {
        return new LegacyPaymentScheduleReservation(
                code,
                label,
                tenorDays,
                revision,
                cost,
                entityCode,
                locale,
                timezone,
                region,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
