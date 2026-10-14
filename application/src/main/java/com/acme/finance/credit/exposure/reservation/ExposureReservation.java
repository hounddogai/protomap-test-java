package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.text.Text;

/** A exposure reservation. Its code is unique within a tenant. */
public final class ExposureReservation {
    private final String code;
    private final String name;
    private final double minimum;
    private final String costCenter;
    private final String segment;
    private ExposureReservationStatus status;

    public ExposureReservation(
            String code,
            String name,
            double minimum,
            String costCenter,
            String segment,
            ExposureReservationStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.costCenter = costCenter;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getSegment() {
        return segment;
    }

    public ExposureReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureReservationStatus status) {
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

    public boolean canMoveTo(ExposureReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ExposureReservationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ExposureReservationStatus.REJECTED || next == ExposureReservationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ExposureReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ExposureReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return minimum;
    }

    public ExposureReservation copy() {
        return new ExposureReservation(code, name, minimum, costCenter, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
