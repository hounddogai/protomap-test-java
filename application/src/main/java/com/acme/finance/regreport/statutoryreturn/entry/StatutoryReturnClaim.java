package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A statutory return claim as the statutory return team keeps it. */
public final class StatutoryReturnClaim {
    private final String code;
    private String label;
    private double interestRate;
    private final String source;
    private final int attempts;
    private final double taxRate;
    private final boolean active;
    private String glAccount;
    private final int priority;
    private final Map<String, String> attributes;
    private final double amount;
    private StatutoryReturnClaimStatus status;

    public StatutoryReturnClaim(
            String code,
            String label,
            double interestRate,
            String source,
            int attempts,
            double taxRate,
            boolean active,
            String glAccount,
            int priority,
            Map<String, String> attributes,
            double amount,
            StatutoryReturnClaimStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.source = source;
        this.attempts = attempts;
        this.taxRate = taxRate;
        this.active = active;
        this.glAccount = glAccount;
        this.priority = priority;
        this.attributes = attributes;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getSource() {
        return source;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isActive() {
        return active;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getPriority() {
        return priority;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public StatutoryReturnClaimStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == StatutoryReturnClaimStatus.RUNNING || next == StatutoryReturnClaimStatus.FAILED;
            }
            case QUEUED -> {
                return next == StatutoryReturnClaimStatus.DONE || next == StatutoryReturnClaimStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == StatutoryReturnClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "statutory return claim", code);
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

    public double projectedVolume() {
        return Math.round((double) attempts * taxRate * 100.0) / 100.0;
    }

    public StatutoryReturnClaim copy() {
        return new StatutoryReturnClaim(
                code,
                label,
                interestRate,
                source,
                attempts,
                taxRate,
                active,
                glAccount,
                priority,
                attributes,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
