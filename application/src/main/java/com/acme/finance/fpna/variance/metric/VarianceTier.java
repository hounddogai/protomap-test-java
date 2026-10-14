package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.text.Text;

/** The record of a variance tier and its current status. */
public final class VarianceTier {
    private final String code;
    private final String name;
    private final String channel;
    private final String notes;
    private final String invoiceRef;
    private final int priority;
    private final String glAccount;
    private final double margin;
    private final int tenorDays;
    private final String contactEmail;
    private final double interestRate;
    private VarianceTierStatus status;

    public VarianceTier(
            String code,
            String name,
            String channel,
            String notes,
            String invoiceRef,
            int priority,
            String glAccount,
            double margin,
            int tenorDays,
            String contactEmail,
            double interestRate,
            VarianceTierStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.notes = notes;
        this.invoiceRef = invoiceRef;
        this.priority = priority;
        this.glAccount = glAccount;
        this.margin = margin;
        this.tenorDays = tenorDays;
        this.contactEmail = contactEmail;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getPriority() {
        return priority;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getMargin() {
        return margin;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public VarianceTierStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceTierStatus status) {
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

    public boolean canMoveTo(VarianceTierStatus next) {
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
                return next == VarianceTierStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == VarianceTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VarianceTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "variance tier", code);
    }

    public double effectiveVolume() {
        return Math.round((double) tenorDays * margin * 100.0) / 100.0;
    }

    public VarianceTier copy() {
        return new VarianceTier(
                code,
                name,
                channel,
                notes,
                invoiceRef,
                priority,
                glAccount,
                margin,
                tenorDays,
                contactEmail,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
