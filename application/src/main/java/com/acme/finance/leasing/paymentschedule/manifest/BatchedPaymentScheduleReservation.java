package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A batched payment schedule reservation as the payment schedule team keeps it. */
public final class BatchedPaymentScheduleReservation {
    private final String code;
    private final String label;
    private final int batchSize;
    private final int graceDays;
    private final String locale;
    private final Map<String, String> attributes;
    private final boolean approved;
    private final boolean active;
    private BatchedPaymentScheduleReservationStatus status;

    public BatchedPaymentScheduleReservation(
            String code,
            String label,
            int batchSize,
            int graceDays,
            String locale,
            Map<String, String> attributes,
            boolean approved,
            boolean active,
            BatchedPaymentScheduleReservationStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.graceDays = graceDays;
        this.locale = locale;
        this.attributes = attributes;
        this.approved = approved;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getLocale() {
        return locale;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isActive() {
        return active;
    }

    public BatchedPaymentScheduleReservationStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPaymentScheduleReservationStatus status) {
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

    public boolean canMoveTo(BatchedPaymentScheduleReservationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == BatchedPaymentScheduleReservationStatus.RUNNING || next == BatchedPaymentScheduleReservationStatus.DONE;
            }
            case RUNNING -> {
                return next == BatchedPaymentScheduleReservationStatus.DONE || next == BatchedPaymentScheduleReservationStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedPaymentScheduleReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched payment schedule reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched payment schedule reservation", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netVolume() {
        return Math.round((double) graceDays * (double) batchSize * 100.0) / 100.0;
    }

    public BatchedPaymentScheduleReservation copy() {
        return new BatchedPaymentScheduleReservation(
                code,
                label,
                batchSize,
                graceDays,
                locale,
                attributes,
                approved,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
