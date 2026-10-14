package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.text.Text;

/** A journal bundle as the journal team keeps it. */
public final class JournalBundle {
    private final String code;
    private final String name;
    private final String contactEmail;
    private int updatedAt;
    private final String checksum;
    private final int attempts;
    private final double principal;
    private final String source;
    private final double amount;
    private final double floorValue;
    private JournalBundleStatus status;

    public JournalBundle(
            String code,
            String name,
            String contactEmail,
            int updatedAt,
            String checksum,
            int attempts,
            double principal,
            String source,
            double amount,
            double floorValue,
            JournalBundleStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.updatedAt = updatedAt;
        this.checksum = checksum;
        this.attempts = attempts;
        this.principal = principal;
        this.source = source;
        this.amount = amount;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSource() {
        return source;
    }

    public double getAmount() {
        return amount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public JournalBundleStatus getStatus() {
        return status;
    }

    public void setStatus(JournalBundleStatus status) {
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

    public boolean canMoveTo(JournalBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == JournalBundleStatus.WITHDRAWN;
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

    public void moveTo(JournalBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((floorValue - principal) * 100.0) / 100.0;
    }

    public JournalBundle copy() {
        return new JournalBundle(
                code,
                name,
                contactEmail,
                updatedAt,
                checksum,
                attempts,
                principal,
                source,
                amount,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
