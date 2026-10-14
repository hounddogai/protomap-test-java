package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.text.Text;

/** One fallback allocation assignment, with what the planners need to act on it. */
public final class FallbackAllocationAssignment {
    private String code;
    private String title;
    private int retries;
    private String checksum;
    private double taxRate;
    private String timezone;
    private final double principal;
    private FallbackAllocationAssignmentStatus status;

    public FallbackAllocationAssignment(
            String code,
            String title,
            int retries,
            String checksum,
            double taxRate,
            String timezone,
            double principal,
            FallbackAllocationAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.checksum = checksum;
        this.taxRate = taxRate;
        this.timezone = timezone;
        this.principal = principal;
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

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getPrincipal() {
        return principal;
    }

    public FallbackAllocationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackAllocationAssignmentStatus status) {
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

    public boolean canMoveTo(FallbackAllocationAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackAllocationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback allocation assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round(taxRate * principal * 100.0) / 100.0;
    }

    public FallbackAllocationAssignment copy() {
        return new FallbackAllocationAssignment(code, title, retries, checksum, taxRate, timezone, principal, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
