package com.acme.finance.ops.leasingpublisher;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklistNotificationServiceGrpc;
import com.acme.financeportal.v1.GetCloseChecklistPreferencesRequest;
import com.acme.patients.v1.CalculatePatientRequest;
import com.acme.patients.v1.PatientCalculationServiceGrpc;

/** Reads acme.financeportal.v1.CloseChecklistNotificationService/GetCloseChecklistPreferences and hands what it keeps to acme.patients.v1.PatientCalculationService. */
final class ExportCloseChecklistPreferencesId {
    private ExportCloseChecklistPreferencesId() {}

    /** What the job keeps of each GetCloseChecklistPreferences response. */
    record Fields(String closeChecklistId, String number, String correlationId) {}

    /** Sends entries to acme.patients.v1.PatientCalculationService. */
    static final class PatientCalculationSink {
        private final PatientCalculationServiceGrpc.PatientCalculationServiceBlockingStub stub;

        PatientCalculationSink(ChannelRegistry channels) {
            this.stub = PatientCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.patients.v1.PatientCalculationService"));
        }

        void send(Fields entry) {
            stub.calculatePatient(CalculatePatientRequest.newBuilder()
                    .setDetails(CalculatePatientRequest.Details.newBuilder().setCurrencyCode(entry.correlationId()))
                    .setReason(entry.number())
                    .setPatientId(entry.closeChecklistId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = CloseChecklistNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistNotificationService"));
        var response = source.getCloseChecklistPreferences(GetCloseChecklistPreferencesRequest.newBuilder().setCloseChecklistId("primary-export-close-checklist-preferences-id").build());
        Fields entry = new Fields(
                response.getCloseChecklist().getCloseChecklistId(),
                Text.normalize(response.getCloseChecklist().getNumber()),
                response.getResult().getCorrelationId());
        new PatientCalculationSink(channels).send(entry);
    }
}
