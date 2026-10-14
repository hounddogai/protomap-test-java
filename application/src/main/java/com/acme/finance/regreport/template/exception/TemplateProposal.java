package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.text.Text;

/** A template proposal as the template team keeps it. */
public final class TemplateProposal {
    private final String code;
    private String label;
    private final int windowDays;
    private final int capacity;
    private final double margin;
    private int startsAt;
    private final String notes;
    private String counterparty;
    private final String source;
    private TemplateProposalStatus status;

    public TemplateProposal(
            String code,
            String label,
            int windowDays,
            int capacity,
            double margin,
            int startsAt,
            String notes,
            String counterparty,
            String source,
            TemplateProposalStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.capacity = capacity;
        this.margin = margin;
        this.startsAt = startsAt;
        this.notes = notes;
        this.counterparty = counterparty;
        this.source = source;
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

    public int getWindowDays() {
        return windowDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMargin() {
        return margin;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getNotes() {
        return notes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getSource() {
        return source;
    }

    public TemplateProposalStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateProposalStatus status) {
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

    public boolean canMoveTo(TemplateProposalStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TemplateProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round((double) startsAt * (double) windowDays * 100.0) / 100.0;
    }

    public TemplateProposal copy() {
        return new TemplateProposal(
                code,
                label,
                windowDays,
                capacity,
                margin,
                startsAt,
                notes,
                counterparty,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
