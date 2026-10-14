package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.text.Text;

/** A renewal allocation. Its code is unique within a tenant. */
public final class RenewalAllocation {
    private final String code;
    private final String title;
    private final String category;
    private int expiresAt;
    private final String counterparty;
    private final String country;
    private RenewalAllocationStatus status;

    public RenewalAllocation(
            String code,
            String title,
            String category,
            int expiresAt,
            String counterparty,
            String country,
            RenewalAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.expiresAt = expiresAt;
        this.counterparty = counterparty;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCountry() {
        return country;
    }

    public RenewalAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalAllocationStatus status) {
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

    public boolean canMoveTo(RenewalAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RenewalAllocationStatus.VALIDATED || next == RenewalAllocationStatus.PUBLISHED;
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

    public void moveTo(RenewalAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public RenewalAllocation copy() {
        return new RenewalAllocation(code, title, category, expiresAt, counterparty, country, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
