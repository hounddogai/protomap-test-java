package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;

/** A bank statement request as the bank statement team keeps it. */
public final class BankStatementRequest {
    private String code;
    private final String label;
    private int graceDays;
    private final int bookingDate;
    private final String timezone;
    private final boolean archived;
    private String counterparty;
    private final String costCenter;
    private int endsAt;
    private final double minimum;
    private int version;
    private BankStatementRequestStatus status;

    public BankStatementRequest(
            String code,
            String label,
            int graceDays,
            int bookingDate,
            String timezone,
            boolean archived,
            String counterparty,
            String costCenter,
            int endsAt,
            double minimum,
            int version,
            BankStatementRequestStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.bookingDate = bookingDate;
        this.timezone = timezone;
        this.archived = archived;
        this.counterparty = counterparty;
        this.costCenter = costCenter;
        this.endsAt = endsAt;
        this.minimum = minimum;
        this.version = version;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public BankStatementRequestStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementRequestStatus status) {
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

    public boolean canMoveTo(BankStatementRequestStatus next) {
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BankStatementRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round(((double) version - (double) endsAt) * 100.0) / 100.0;
    }

    public BankStatementRequest copy() {
        return new BankStatementRequest(
                code,
                label,
                graceDays,
                bookingDate,
                timezone,
                archived,
                counterparty,
                costCenter,
                endsAt,
                minimum,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
