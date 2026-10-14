package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.text.Text;

/** A tiered policy breach reservation. Its code is unique within a tenant. */
public final class TieredPolicyBreachReservation {
    private String code;
    private String label;
    private final boolean visible;
    private String checksum;
    private final double principal;
    private int revision;
    private int endsAt;
    private final int priority;
    private final String phone;
    private final int graceDays;
    private final int updatedAt;
    private TieredPolicyBreachReservationStatus status;

    public TieredPolicyBreachReservation(
            String code,
            String label,
            boolean visible,
            String checksum,
            double principal,
            int revision,
            int endsAt,
            int priority,
            String phone,
            int graceDays,
            int updatedAt,
            TieredPolicyBreachReservationStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.checksum = checksum;
        this.principal = principal;
        this.revision = revision;
        this.endsAt = endsAt;
        this.priority = priority;
        this.phone = phone;
        this.graceDays = graceDays;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getPriority() {
        return priority;
    }

    public String getPhone() {
        return phone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public TieredPolicyBreachReservationStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPolicyBreachReservationStatus status) {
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

    public boolean canMoveTo(TieredPolicyBreachReservationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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
                return next == TieredPolicyBreachReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredPolicyBreachReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered policy breach reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) graceDays + (double) updatedAt) * 100.0) / 100.0;
    }

    public TieredPolicyBreachReservation copy() {
        return new TieredPolicyBreachReservation(
                code,
                label,
                visible,
                checksum,
                principal,
                revision,
                endsAt,
                priority,
                phone,
                graceDays,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
