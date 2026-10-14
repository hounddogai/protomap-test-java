package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;

/** A primary allocation profile. Its code is unique within a tenant. */
public final class PrimaryAllocationProfile {
    private String code;
    private String title;
    private int graceDays;
    private final double discount;
    private String label;
    private PrimaryAllocationProfileStatus status;

    public PrimaryAllocationProfile(
            String code,
            String title,
            int graceDays,
            double discount,
            String label,
            PrimaryAllocationProfileStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.discount = discount;
        this.label = label;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getDiscount() {
        return discount;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public PrimaryAllocationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAllocationProfileStatus status) {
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

    public boolean canMoveTo(PrimaryAllocationProfileStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryAllocationProfileStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PrimaryAllocationProfileStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAllocationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary allocation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary allocation profile", code);
    }

    public double netExposure() {
        return Math.round(((double) graceDays + discount) * 100.0) / 100.0;
    }

    public PrimaryAllocationProfile copy() {
        return new PrimaryAllocationProfile(code, title, graceDays, discount, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
