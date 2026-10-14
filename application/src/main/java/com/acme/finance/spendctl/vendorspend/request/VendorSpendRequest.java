package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.text.Text;

/** A vendor spend request. Its code is unique within a tenant. */
public final class VendorSpendRequest {
    private final String code;
    private final String name;
    private final int graceDays;
    private int createdAt;
    private final String summary;
    private final String entityCode;
    private final String ledgerCode;
    private VendorSpendRequestStatus status;

    public VendorSpendRequest(
            String code,
            String name,
            int graceDays,
            int createdAt,
            String summary,
            String entityCode,
            String ledgerCode,
            VendorSpendRequestStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.createdAt = createdAt;
        this.summary = summary;
        this.entityCode = entityCode;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public VendorSpendRequestStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendRequestStatus status) {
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

    public boolean canMoveTo(VendorSpendRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == VendorSpendRequestStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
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

    public void moveTo(VendorSpendRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) createdAt - (double) graceDays) * 100.0) / 100.0;
    }

    public VendorSpendRequest copy() {
        return new VendorSpendRequest(code, name, graceDays, createdAt, summary, entityCode, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
