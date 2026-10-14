package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.text.Text;

/** One tax lot assignment, with what the planners need to act on it. */
public final class TaxLotAssignment {
    private final String code;
    private String name;
    private final double exposure;
    private int expiresAt;
    private final String locale;
    private TaxLotAssignmentStatus status;

    public TaxLotAssignment(
            String code,
            String name,
            double exposure,
            int expiresAt,
            String locale,
            TaxLotAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.expiresAt = expiresAt;
        this.locale = locale;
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

    public double getExposure() {
        return exposure;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLocale() {
        return locale;
    }

    public TaxLotAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotAssignmentStatus status) {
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

    public boolean canMoveTo(TaxLotAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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
                return next == TaxLotAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TaxLotAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax lot assignment", code);
    }

    public double projectedVolume() {
        return Math.round((exposure - (double) expiresAt) * 100.0) / 100.0;
    }

    public TaxLotAssignment copy() {
        return new TaxLotAssignment(code, name, exposure, expiresAt, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
