package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.text.Text;

/** A filing assignment as the filing team keeps it. */
public final class FilingAssignment {
    private String code;
    private String title;
    private final String invoiceRef;
    private int attempts;
    private String name;
    private int durationMinutes;
    private final String summary;
    private FilingAssignmentStatus status;

    public FilingAssignment(
            String code,
            String title,
            String invoiceRef,
            int attempts,
            String name,
            int durationMinutes,
            String summary,
            FilingAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.attempts = attempts;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.summary = summary;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getSummary() {
        return summary;
    }

    public FilingAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(FilingAssignmentStatus status) {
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

    public boolean canMoveTo(FilingAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingAssignmentStatus.APPROVED;
            }
            case APPROVED -> {
                return next == FilingAssignmentStatus.REJECTED || next == FilingAssignmentStatus.WITHDRAWN;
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

    public void moveTo(FilingAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) durationMinutes + (double) attempts) * 100.0) / 100.0;
    }

    public FilingAssignment copy() {
        return new FilingAssignment(code, title, invoiceRef, attempts, name, durationMinutes, summary, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
