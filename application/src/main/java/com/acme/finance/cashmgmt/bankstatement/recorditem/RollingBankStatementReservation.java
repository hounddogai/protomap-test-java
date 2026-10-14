package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling bank statement reservation as the bank statement team keeps it. */
public final class RollingBankStatementReservation {
    private final String code;
    private String name;
    private final Map<String, String> attributes;
    private String summary;
    private double principal;
    private final boolean approved;
    private RollingBankStatementReservationStatus status;

    public RollingBankStatementReservation(
            String code,
            String name,
            Map<String, String> attributes,
            String summary,
            double principal,
            boolean approved,
            RollingBankStatementReservationStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.summary = summary;
        this.principal = principal;
        this.approved = approved;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public boolean isApproved() {
        return approved;
    }

    public RollingBankStatementReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RollingBankStatementReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingBankStatementReservationStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RollingBankStatementReservationStatus.DRAINING || next == RollingBankStatementReservationStatus.STOPPED;
            }
            case READY -> {
                return next == RollingBankStatementReservationStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingBankStatementReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling bank statement reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling bank statement reservation", code);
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

    public double measuredValue() {
        return principal;
    }

    public RollingBankStatementReservation copy() {
        return new RollingBankStatementReservation(code, name, attributes, summary, principal, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
