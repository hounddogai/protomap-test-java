package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.text.Text;

/** One journal allocation, with what the planners need to act on it. */
public final class JournalAllocation {
    private String code;
    private String name;
    private final double minimum;
    private final int quantity;
    private String category;
    private final int retries;
    private String country;
    private double ratio;
    private int createdAt;
    private JournalAllocationStatus status;

    public JournalAllocation(
            String code,
            String name,
            double minimum,
            int quantity,
            String category,
            int retries,
            String country,
            double ratio,
            int createdAt,
            JournalAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.quantity = quantity;
        this.category = category;
        this.retries = retries;
        this.country = country;
        this.ratio = ratio;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRetries() {
        return retries;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public JournalAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(JournalAllocationStatus status) {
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

    public boolean canMoveTo(JournalAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == JournalAllocationStatus.APPROVED || next == JournalAllocationStatus.WITHDRAWN;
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
                return next == JournalAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(JournalAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "journal allocation", code);
    }

    public double projectedVolume() {
        return Math.round((minimum + (double) createdAt) * 100.0) / 100.0;
    }

    public JournalAllocation copy() {
        return new JournalAllocation(
                code,
                name,
                minimum,
                quantity,
                category,
                retries,
                country,
                ratio,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
