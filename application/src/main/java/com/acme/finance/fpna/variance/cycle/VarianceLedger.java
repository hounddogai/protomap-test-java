package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a variance ledger and its current status. */
public final class VarianceLedger {
    private String code;
    private String title;
    private final String segment;
    private final boolean archived;
    private String label;
    private int windowDays;
    private double principal;
    private final String externalRef;
    private final String currency;
    private VarianceLedgerStatus status;

    public VarianceLedger(
            String code,
            String title,
            String segment,
            boolean archived,
            String label,
            int windowDays,
            double principal,
            String externalRef,
            String currency,
            VarianceLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.archived = archived;
        this.label = label;
        this.windowDays = windowDays;
        this.principal = principal;
        this.externalRef = externalRef;
        this.currency = currency;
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

    public String getSegment() {
        return segment;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCurrency() {
        return currency;
    }

    public VarianceLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceLedgerStatus status) {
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

    public boolean canMoveTo(VarianceLedgerStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == VarianceLedgerStatus.DONE || next == VarianceLedgerStatus.FAILED;
            }
            case RUNNING -> {
                return next == VarianceLedgerStatus.DONE || next == VarianceLedgerStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VarianceLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double netValue() {
        return Math.round(principal * (double) windowDays * 100.0) / 100.0;
    }

    public VarianceLedger copy() {
        return new VarianceLedger(
                code,
                title,
                segment,
                archived,
                label,
                windowDays,
                principal,
                externalRef,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
